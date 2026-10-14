package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation proposal and its current status. */
public final class ConsolidationProposal {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private final String country;
    private final String timezone;
    private final int durationMinutes;
    private final int attempts;
    private int updatedAt;
    private final int windowDays;
    private final String costCenter;
    private final double budget;
    private ConsolidationProposalStatus status;

    public ConsolidationProposal(
            String code,
            String label,
            double approvalLimit,
            String country,
            String timezone,
            int durationMinutes,
            int attempts,
            int updatedAt,
            int windowDays,
            String costCenter,
            double budget,
            ConsolidationProposalStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.country = country;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.attempts = attempts;
        this.updatedAt = updatedAt;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCountry() {
        return country;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getBudget() {
        return budget;
    }

    public ConsolidationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationProposalStatus status) {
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

    public boolean canMoveTo(ConsolidationProposalStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ConsolidationProposalStatus.REJECTED || next == ConsolidationProposalStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ConsolidationProposalStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation proposal", code);
    }

    public double adjustedValue() {
        return Math.round((budget - (double) updatedAt) * 100.0) / 100.0;
    }

    public ConsolidationProposal copy() {
        return new ConsolidationProposal(
                code,
                label,
                approvalLimit,
                country,
                timezone,
                durationMinutes,
                attempts,
                updatedAt,
                windowDays,
                costCenter,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
