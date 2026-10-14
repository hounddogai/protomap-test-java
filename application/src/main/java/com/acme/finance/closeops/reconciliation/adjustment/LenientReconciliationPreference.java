package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.text.Text;

/** A lenient reconciliation preference. Its code is unique within a tenant. */
public final class LenientReconciliationPreference {
    private final String code;
    private String name;
    private final String externalRef;
    private final String label;
    private final String phone;
    private final int quantity;
    private LenientReconciliationPreferenceStatus status;

    public LenientReconciliationPreference(
            String code,
            String name,
            String externalRef,
            String label,
            String phone,
            int quantity,
            LenientReconciliationPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.label = label;
        this.phone = phone;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public int getQuantity() {
        return quantity;
    }

    public LenientReconciliationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LenientReconciliationPreferenceStatus status) {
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

    public boolean canMoveTo(LenientReconciliationPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == LenientReconciliationPreferenceStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == LenientReconciliationPreferenceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientReconciliationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient reconciliation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public LenientReconciliationPreference copy() {
        return new LenientReconciliationPreference(code, name, externalRef, label, phone, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
