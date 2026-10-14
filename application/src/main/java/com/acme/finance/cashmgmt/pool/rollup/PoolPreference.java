package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a pool preference and its current status. */
public final class PoolPreference {
    private String code;
    private final String title;
    private final double weight;
    private String counterparty;
    private String ledgerCode;
    private PoolPreferenceStatus status;

    public PoolPreference(
            String code,
            String title,
            double weight,
            String counterparty,
            String ledgerCode,
            PoolPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.counterparty = counterparty;
        this.ledgerCode = ledgerCode;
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

    public double getWeight() {
        return weight;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public PoolPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PoolPreferenceStatus status) {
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

    public boolean canMoveTo(PoolPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PoolPreferenceStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PoolPreferenceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PoolPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pool preference", code);
    }

    public double measuredValue() {
        return weight;
    }

    public PoolPreference copy() {
        return new PoolPreference(code, title, weight, counterparty, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
