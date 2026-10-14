package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;

/** One adaptive approval chain assignment, with what the planners need to act on it. */
public final class AdaptiveApprovalChainAssignment {
    private final String code;
    private final String name;
    private String entityCode;
    private String checksum;
    private final String currency;
    private final String counterparty;
    private final double margin;
    private final int limit;
    private final int graceDays;
    private final double maximum;
    private final int attempts;
    private AdaptiveApprovalChainAssignmentStatus status;

    public AdaptiveApprovalChainAssignment(
            String code,
            String name,
            String entityCode,
            String checksum,
            String currency,
            String counterparty,
            double margin,
            int limit,
            int graceDays,
            double maximum,
            int attempts,
            AdaptiveApprovalChainAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.checksum = checksum;
        this.currency = currency;
        this.counterparty = counterparty;
        this.margin = margin;
        this.limit = limit;
        this.graceDays = graceDays;
        this.maximum = maximum;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMargin() {
        return margin;
    }

    public int getLimit() {
        return limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getAttempts() {
        return attempts;
    }

    public AdaptiveApprovalChainAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveApprovalChainAssignmentStatus status) {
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

    public boolean canMoveTo(AdaptiveApprovalChainAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == AdaptiveApprovalChainAssignmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveApprovalChainAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive approval chain assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round((maximum + (double) graceDays) * 100.0) / 100.0;
    }

    public AdaptiveApprovalChainAssignment copy() {
        return new AdaptiveApprovalChainAssignment(
                code,
                name,
                entityCode,
                checksum,
                currency,
                counterparty,
                margin,
                limit,
                graceDays,
                maximum,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
