package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a weighted contract assignment and its current status. */
public final class WeightedContractAssignment {
    private final String code;
    private String label;
    private double approvalLimit;
    private final String source;
    private String locale;
    private final double taxRate;
    private final double weight;
    private final int tenorDays;
    private final double interestRate;
    private final int sequence;
    private final String description;
    private WeightedContractAssignmentStatus status;

    public WeightedContractAssignment(
            String code,
            String label,
            double approvalLimit,
            String source,
            String locale,
            double taxRate,
            double weight,
            int tenorDays,
            double interestRate,
            int sequence,
            String description,
            WeightedContractAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.source = source;
        this.locale = locale;
        this.taxRate = taxRate;
        this.weight = weight;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.description = description;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getSource() {
        return source;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public String getDescription() {
        return description;
    }

    public WeightedContractAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedContractAssignmentStatus status) {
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

    public boolean canMoveTo(WeightedContractAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WeightedContractAssignmentStatus.APPROVED || next == WeightedContractAssignmentStatus.REJECTED;
            }
            case APPROVED -> {
                return next == WeightedContractAssignmentStatus.REJECTED || next == WeightedContractAssignmentStatus.WITHDRAWN;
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

    public void moveTo(WeightedContractAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted contract assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveTotal() {
        return Math.round((taxRate + weight) * 100.0) / 100.0;
    }

    public WeightedContractAssignment copy() {
        return new WeightedContractAssignment(
                code,
                label,
                approvalLimit,
                source,
                locale,
                taxRate,
                weight,
                tenorDays,
                interestRate,
                sequence,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
