package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;

/** One legacy approval chain segment, with what the planners need to act on it. */
public final class LegacyApprovalChainSegment {
    private String code;
    private String label;
    private final String category;
    private final String ownerId;
    private int startsAt;
    private final String entityCode;
    private int limit;
    private final double budget;
    private LegacyApprovalChainSegmentStatus status;

    public LegacyApprovalChainSegment(
            String code,
            String label,
            String category,
            String ownerId,
            int startsAt,
            String entityCode,
            int limit,
            double budget,
            LegacyApprovalChainSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.ownerId = ownerId;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.limit = limit;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getBudget() {
        return budget;
    }

    public LegacyApprovalChainSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyApprovalChainSegmentStatus status) {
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

    public boolean canMoveTo(LegacyApprovalChainSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyApprovalChainSegmentStatus.IN_PROGRESS || next == LegacyApprovalChainSegmentStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LegacyApprovalChainSegmentStatus.COMPLETED || next == LegacyApprovalChainSegmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LegacyApprovalChainSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyApprovalChainSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy approval chain segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy approval chain segment", code);
    }

    public double projectedLoad() {
        return Math.round(((double) limit + budget) * 100.0) / 100.0;
    }

    public LegacyApprovalChainSegment copy() {
        return new LegacyApprovalChainSegment(
                code,
                label,
                category,
                ownerId,
                startsAt,
                entityCode,
                limit,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
