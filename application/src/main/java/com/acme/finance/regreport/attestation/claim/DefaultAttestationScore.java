package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;

/** One default attestation score, with what the planners need to act on it. */
public final class DefaultAttestationScore {
    private String code;
    private String title;
    private double floorValue;
    private final double margin;
    private final double budget;
    private double minimum;
    private DefaultAttestationScoreStatus status;

    public DefaultAttestationScore(
            String code,
            String title,
            double floorValue,
            double margin,
            double budget,
            double minimum,
            DefaultAttestationScoreStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.margin = margin;
        this.budget = budget;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public double getBudget() {
        return budget;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public DefaultAttestationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAttestationScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultAttestationScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultAttestationScoreStatus.ACTIVE || next == DefaultAttestationScoreStatus.CLOSED;
            }
            case PENDING -> {
                return next == DefaultAttestationScoreStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == DefaultAttestationScoreStatus.SUSPENDED || next == DefaultAttestationScoreStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultAttestationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default attestation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round((margin - floorValue) * 100.0) / 100.0;
    }

    public DefaultAttestationScore copy() {
        return new DefaultAttestationScore(code, title, floorValue, margin, budget, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
