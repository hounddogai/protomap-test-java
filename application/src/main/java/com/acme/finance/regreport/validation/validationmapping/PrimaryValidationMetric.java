package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.text.Text;

/** The record of a primary validation metric and its current status. */
public final class PrimaryValidationMetric {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final double weight;
    private final boolean archived;
    private final String phone;
    private final String contactEmail;
    private final String counterparty;
    private final double principal;
    private PrimaryValidationMetricStatus status;

    public PrimaryValidationMetric(
            String code,
            String name,
            double approvalLimit,
            double weight,
            boolean archived,
            String phone,
            String contactEmail,
            String counterparty,
            double principal,
            PrimaryValidationMetricStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.weight = weight;
        this.archived = archived;
        this.phone = phone;
        this.contactEmail = contactEmail;
        this.counterparty = counterparty;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getPhone() {
        return phone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getPrincipal() {
        return principal;
    }

    public PrimaryValidationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryValidationMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryValidationMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PrimaryValidationMetricStatus.DONE || next == PrimaryValidationMetricStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PrimaryValidationMetricStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryValidationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary validation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round((principal - weight) * 100.0) / 100.0;
    }

    public PrimaryValidationMetric copy() {
        return new PrimaryValidationMetric(
                code,
                name,
                approvalLimit,
                weight,
                archived,
                phone,
                contactEmail,
                counterparty,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
