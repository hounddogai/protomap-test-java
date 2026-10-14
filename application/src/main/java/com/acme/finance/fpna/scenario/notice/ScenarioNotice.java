package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.text.Text;

/** The record of a scenario notice and its current status. */
public final class ScenarioNotice {
    private final String code;
    private final String label;
    private final double weight;
    private final int limit;
    private final String ledgerCode;
    private final String notes;
    private final String currency;
    private ScenarioNoticeStatus status;

    public ScenarioNotice(
            String code,
            String label,
            double weight,
            int limit,
            String ledgerCode,
            String notes,
            String currency,
            ScenarioNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.limit = limit;
        this.ledgerCode = ledgerCode;
        this.notes = notes;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public int getLimit() {
        return limit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getNotes() {
        return notes;
    }

    public String getCurrency() {
        return currency;
    }

    public ScenarioNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioNoticeStatus status) {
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

    public boolean canMoveTo(ScenarioNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ScenarioNoticeStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == ScenarioNoticeStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((weight + (double) limit) * 100.0) / 100.0;
    }

    public ScenarioNotice copy() {
        return new ScenarioNotice(code, label, weight, limit, ledgerCode, notes, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
