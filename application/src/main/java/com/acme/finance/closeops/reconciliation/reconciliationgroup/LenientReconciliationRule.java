package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;

/** One lenient reconciliation rule, with what the planners need to act on it. */
public final class LenientReconciliationRule {
    private final String code;
    private final String title;
    private final String source;
    private final double maximum;
    private final double approvalLimit;
    private final int bookingDate;
    private int endsAt;
    private final int updatedAt;
    private LenientReconciliationRuleStatus status;

    public LenientReconciliationRule(
            String code,
            String title,
            String source,
            double maximum,
            double approvalLimit,
            int bookingDate,
            int endsAt,
            int updatedAt,
            LenientReconciliationRuleStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.maximum = maximum;
        this.approvalLimit = approvalLimit;
        this.bookingDate = bookingDate;
        this.endsAt = endsAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSource() {
        return source;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public LenientReconciliationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientReconciliationRuleStatus status) {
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

    public boolean canMoveTo(LenientReconciliationRuleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == LenientReconciliationRuleStatus.PUBLISHED || next == LenientReconciliationRuleStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientReconciliationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient reconciliation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lenient reconciliation rule", code);
    }

    public double netVolume() {
        return Math.round((double) bookingDate * approvalLimit * 100.0) / 100.0;
    }

    public LenientReconciliationRule copy() {
        return new LenientReconciliationRule(
                code,
                title,
                source,
                maximum,
                approvalLimit,
                bookingDate,
                endsAt,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
