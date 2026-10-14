package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped allocation drafts. Empty fields match all. */
public record CappedAllocationDraftQuery(String segment, int minRevision, List<String> statuses, int limit) {
    public boolean matches(CappedAllocationDraft item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedAllocationDraft> apply(List<CappedAllocationDraft> items) {
        List<CappedAllocationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
