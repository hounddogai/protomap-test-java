package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.text.Text;

/** The record of a contract preference and its current status. */
public final class ContractPreference {
    private String code;
    private final String title;
    private String unit;
    private String country;
    private final int valueDate;
    private ContractPreferenceStatus status;

    public ContractPreference(
            String code,
            String title,
            String unit,
            String country,
            int valueDate,
            ContractPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.country = country;
        this.valueDate = valueDate;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ContractPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ContractPreferenceStatus status) {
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

    public boolean canMoveTo(ContractPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ContractPreferenceStatus.PUBLISHED || next == ContractPreferenceStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ContractPreferenceStatus.PUBLISHED || next == ContractPreferenceStatus.RETIRED;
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

    public void moveTo(ContractPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public ContractPreference copy() {
        return new ContractPreference(code, title, unit, country, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
