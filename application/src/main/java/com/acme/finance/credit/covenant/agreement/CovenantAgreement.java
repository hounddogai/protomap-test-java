package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.text.Text;

/** A covenant agreement as the covenant team keeps it. */
public final class CovenantAgreement {
    private final String code;
    private final String label;
    private final int valueDate;
    private final double budget;
    private final String externalRef;
    private final int windowDays;
    private int createdAt;
    private final double maximum;
    private final int updatedAt;
    private CovenantAgreementStatus status;

    public CovenantAgreement(
            String code,
            String label,
            int valueDate,
            double budget,
            String externalRef,
            int windowDays,
            int createdAt,
            double maximum,
            int updatedAt,
            CovenantAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.budget = budget;
        this.externalRef = externalRef;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.maximum = maximum;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getBudget() {
        return budget;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public CovenantAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantAgreementStatus status) {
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

    public boolean canMoveTo(CovenantAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CovenantAgreementStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CovenantAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant agreement", code);
    }

    public double projectedVolume() {
        return Math.round(((double) windowDays + (double) createdAt) * 100.0) / 100.0;
    }

    public CovenantAgreement copy() {
        return new CovenantAgreement(
                code,
                label,
                valueDate,
                budget,
                externalRef,
                windowDays,
                createdAt,
                maximum,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
