package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scheduled right of use allocation. Its code is unique within a tenant. */
public final class ScheduledRightOfUseAllocation {
    private String code;
    private final String title;
    private final int attempts;
    private final List<String> tags;
    private int limit;
    private int graceDays;
    private ScheduledRightOfUseAllocationStatus status;

    public ScheduledRightOfUseAllocation(
            String code,
            String title,
            int attempts,
            List<String> tags,
            int limit,
            int graceDays,
            ScheduledRightOfUseAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.tags = tags;
        this.limit = limit;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public ScheduledRightOfUseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRightOfUseAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledRightOfUseAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledRightOfUseAllocationStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScheduledRightOfUseAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRightOfUseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled right of use allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) graceDays - (double) limit) * 100.0) / 100.0;
    }

    public ScheduledRightOfUseAllocation copy() {
        return new ScheduledRightOfUseAllocation(code, title, attempts, tags, limit, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
