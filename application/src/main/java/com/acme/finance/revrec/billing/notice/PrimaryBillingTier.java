package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.text.Text;

/** One primary billing tier, with what the planners need to act on it. */
public final class PrimaryBillingTier {
    private final String code;
    private final String title;
    private final String entityCode;
    private final double principal;
    private final String reviewer;
    private int startsAt;
    private final int priority;
    private final int valueDate;
    private final boolean pinned;
    private PrimaryBillingTierStatus status;

    public PrimaryBillingTier(
            String code,
            String title,
            String entityCode,
            double principal,
            String reviewer,
            int startsAt,
            int priority,
            int valueDate,
            boolean pinned,
            PrimaryBillingTierStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.principal = principal;
        this.reviewer = reviewer;
        this.startsAt = startsAt;
        this.priority = priority;
        this.valueDate = valueDate;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getPriority() {
        return priority;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public PrimaryBillingTierStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryBillingTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryBillingTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimaryBillingTierStatus.REVOKED || next == PrimaryBillingTierStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PrimaryBillingTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryBillingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary billing tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round(((double) priority + (double) startsAt) * 100.0) / 100.0;
    }

    public PrimaryBillingTier copy() {
        return new PrimaryBillingTier(
                code,
                title,
                entityCode,
                principal,
                reviewer,
                startsAt,
                priority,
                valueDate,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
