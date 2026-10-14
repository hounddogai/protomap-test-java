package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.text.Text;

/** One period close assignment, with what the planners need to act on it. */
public final class PeriodCloseAssignment {
    private final String code;
    private String label;
    private final String ledgerCode;
    private final double principal;
    private final String contactEmail;
    private final double rate;
    private final String costCenter;
    private int expiresAt;
    private PeriodCloseAssignmentStatus status;

    public PeriodCloseAssignment(
            String code,
            String label,
            String ledgerCode,
            double principal,
            String contactEmail,
            double rate,
            String costCenter,
            int expiresAt,
            PeriodCloseAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.principal = principal;
        this.contactEmail = contactEmail;
        this.rate = rate;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRate() {
        return rate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public PeriodCloseAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseAssignmentStatus status) {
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

    public boolean canMoveTo(PeriodCloseAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PeriodCloseAssignmentStatus.APPROVED || next == PeriodCloseAssignmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PeriodCloseAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "period close assignment", code);
    }

    public double effectiveVolume() {
        return Math.round((rate - principal) * 100.0) / 100.0;
    }

    public PeriodCloseAssignment copy() {
        return new PeriodCloseAssignment(
                code,
                label,
                ledgerCode,
                principal,
                contactEmail,
                rate,
                costCenter,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
