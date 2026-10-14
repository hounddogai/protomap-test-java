package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;

/** One capped deferral milestone, with what the planners need to act on it. */
public final class CappedDeferralMilestone {
    private String code;
    private String label;
    private String title;
    private int createdAt;
    private final int valueDate;
    private final int capacity;
    private final double principal;
    private final double discount;
    private final String description;
    private CappedDeferralMilestoneStatus status;

    public CappedDeferralMilestone(
            String code,
            String label,
            String title,
            int createdAt,
            int valueDate,
            int capacity,
            double principal,
            double discount,
            String description,
            CappedDeferralMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.createdAt = createdAt;
        this.valueDate = valueDate;
        this.capacity = capacity;
        this.principal = principal;
        this.discount = discount;
        this.description = description;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getDiscount() {
        return discount;
    }

    public String getDescription() {
        return description;
    }

    public CappedDeferralMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDeferralMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedDeferralMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CappedDeferralMilestoneStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CappedDeferralMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedDeferralMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped deferral milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) createdAt - (double) capacity) * 100.0) / 100.0;
    }

    public CappedDeferralMilestone copy() {
        return new CappedDeferralMilestone(
                code,
                label,
                title,
                createdAt,
                valueDate,
                capacity,
                principal,
                discount,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
