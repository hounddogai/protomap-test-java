package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.text.Text;

/** A purchase card preference as the purchase card team keeps it. */
public final class PurchaseCardPreference {
    private final String code;
    private final String title;
    private int version;
    private final String counterparty;
    private final String glAccount;
    private PurchaseCardPreferenceStatus status;

    public PurchaseCardPreference(
            String code,
            String title,
            int version,
            String counterparty,
            String glAccount,
            PurchaseCardPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.counterparty = counterparty;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PurchaseCardPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardPreferenceStatus status) {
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

    public boolean canMoveTo(PurchaseCardPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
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

    public void moveTo(PurchaseCardPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) version;
    }

    public PurchaseCardPreference copy() {
        return new PurchaseCardPreference(code, title, version, counterparty, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
