package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a default tax lot draft and its current status. */
public final class DefaultTaxLotDraft {
    private final String code;
    private final String label;
    private final String glAccount;
    private final String name;
    private final String category;
    private final int quantity;
    private DefaultTaxLotDraftStatus status;

    public DefaultTaxLotDraft(
            String code,
            String label,
            String glAccount,
            String name,
            String category,
            int quantity,
            DefaultTaxLotDraftStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public DefaultTaxLotDraftStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxLotDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultTaxLotDraftStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DefaultTaxLotDraftStatus.IN_REVIEW || next == DefaultTaxLotDraftStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == DefaultTaxLotDraftStatus.REOPENED;
            }
            case REOPENED -> {
                return next == DefaultTaxLotDraftStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultTaxLotDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax lot draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public DefaultTaxLotDraft copy() {
        return new DefaultTaxLotDraft(code, label, glAccount, name, category, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
