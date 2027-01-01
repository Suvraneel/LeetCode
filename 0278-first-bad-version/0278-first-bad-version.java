/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lt = 1, rt = n;
        while (lt < rt) {
            int mid = lt + (rt - lt) / 2;
            if (isBadVersion(mid))
                rt = mid;
            else
                lt = mid + 1;
        }
        return rt;
    }
}