package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.text.Text;

/** One scenario agreement, with what the planners need to act on it. */
public final class ScenarioAgreement {
    private String code;
    private final String label;
    private String segment;
    private String description;
    private final String ownerId;
    private final double exposure;
    private final String counterparty;
    private double minimum;
    private double discount;
    private ScenarioAgreementStatus status;

    public ScenarioAgreement(
            String code,
            String label,
            String segment,
            String description,
            String ownerId,
            double exposure,
            String counterparty,
            double minimum,
            double discount,
            ScenarioAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.description = description;
        this.ownerId = ownerId;
        this.exposure = exposure;
        this.counterparty = counterparty;
        this.minimum = minimum;
        this.discount = discount;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public ScenarioAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioAgreementStatus status) {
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

    public boolean canMoveTo(ScenarioAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScenarioAgreementStatus.IN_PROGRESS || next == ScenarioAgreementStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round(discount * exposure * 100.0) / 100.0;
    }

    public ScenarioAgreement copy() {
        return new ScenarioAgreement(
                code,
                label,
                segment,
                description,
                ownerId,
                exposure,
                counterparty,
                minimum,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
