package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.text.Text;

/** A forecast draft. Its code is unique within a tenant. */
public final class ForecastDraft {
    private final String code;
    private String label;
    private String unit;
    private final double floorValue;
    private String glAccount;
    private ForecastDraftStatus status;

    public ForecastDraft(
            String code,
            String label,
            String unit,
            double floorValue,
            String glAccount,
            ForecastDraftStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.floorValue = floorValue;
        this.glAccount = glAccount;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public ForecastDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastDraftStatus status) {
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

    public boolean canMoveTo(ForecastDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ForecastDraftStatus.SUSPENDED || next == ForecastDraftStatus.CLOSED;
            }
            case PENDING -> {
                return next == ForecastDraftStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ForecastDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return floorValue;
    }

    public ForecastDraft copy() {
        return new ForecastDraft(code, label, unit, floorValue, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
