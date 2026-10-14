package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One fallback bank statement draft, with what the planners need to act on it. */
public final class FallbackBankStatementDraft {
    private final String code;
    private final String label;
    private final String externalRef;
    private final String category;
    private final String title;
    private final Map<String, String> attributes;
    private final double amount;
    private FallbackBankStatementDraftStatus status;

    public FallbackBankStatementDraft(
            String code,
            String label,
            String externalRef,
            String category,
            String title,
            Map<String, String> attributes,
            double amount,
            FallbackBankStatementDraftStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.category = category;
        this.title = title;
        this.attributes = attributes;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public FallbackBankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackBankStatementDraftStatus status) {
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

    public boolean canMoveTo(FallbackBankStatementDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FallbackBankStatementDraftStatus.VALIDATED || next == FallbackBankStatementDraftStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == FallbackBankStatementDraftStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackBankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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
        return amount;
    }

    public FallbackBankStatementDraft copy() {
        return new FallbackBankStatementDraft(code, label, externalRef, category, title, attributes, amount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
