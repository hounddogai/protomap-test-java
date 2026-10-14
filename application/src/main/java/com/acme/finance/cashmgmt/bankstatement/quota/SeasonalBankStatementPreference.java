package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal bank statement preference. Its code is unique within a tenant. */
public final class SeasonalBankStatementPreference {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final String label;
    private final Map<String, String> attributes;
    private final int limit;
    private SeasonalBankStatementPreferenceStatus status;

    public SeasonalBankStatementPreference(
            String code,
            String title,
            String ledgerCode,
            String label,
            Map<String, String> attributes,
            int limit,
            SeasonalBankStatementPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.label = label;
        this.attributes = attributes;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getLimit() {
        return limit;
    }

    public SeasonalBankStatementPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalBankStatementPreferenceStatus status) {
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

    public boolean canMoveTo(SeasonalBankStatementPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SeasonalBankStatementPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalBankStatementPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal bank statement preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal bank statement preference", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return (double) limit;
    }

    public SeasonalBankStatementPreference copy() {
        return new SeasonalBankStatementPreference(code, title, ledgerCode, label, attributes, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
