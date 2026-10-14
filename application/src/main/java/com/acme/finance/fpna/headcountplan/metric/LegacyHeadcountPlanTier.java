package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.text.Text;

/** One legacy headcount plan tier, with what the planners need to act on it. */
public final class LegacyHeadcountPlanTier {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final int graceDays;
    private final String invoiceRef;
    private final int attempts;
    private final String category;
    private final int sequence;
    private final int priority;
    private LegacyHeadcountPlanTierStatus status;

    public LegacyHeadcountPlanTier(
            String code,
            String name,
            int durationMinutes,
            int graceDays,
            String invoiceRef,
            int attempts,
            String category,
            int sequence,
            int priority,
            LegacyHeadcountPlanTierStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.attempts = attempts;
        this.category = category;
        this.sequence = sequence;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCategory() {
        return category;
    }

    public int getSequence() {
        return sequence;
    }

    public int getPriority() {
        return priority;
    }

    public LegacyHeadcountPlanTierStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyHeadcountPlanTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyHeadcountPlanTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LegacyHeadcountPlanTierStatus.REJECTED || next == LegacyHeadcountPlanTierStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyHeadcountPlanTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy headcount plan tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round((double) priority * (double) attempts * 100.0) / 100.0;
    }

    public LegacyHeadcountPlanTier copy() {
        return new LegacyHeadcountPlanTier(
                code,
                name,
                durationMinutes,
                graceDays,
                invoiceRef,
                attempts,
                category,
                sequence,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
