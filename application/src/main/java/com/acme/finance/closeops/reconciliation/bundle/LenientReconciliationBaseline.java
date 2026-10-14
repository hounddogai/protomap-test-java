package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a lenient reconciliation baseline and its current status. */
public final class LenientReconciliationBaseline {
    private String code;
    private final String label;
    private final String summary;
    private final boolean approved;
    private final String category;
    private final int windowDays;
    private final String invoiceRef;
    private int version;
    private final String glAccount;
    private final double minimum;
    private int expiresAt;
    private LenientReconciliationBaselineStatus status;

    public LenientReconciliationBaseline(
            String code,
            String label,
            String summary,
            boolean approved,
            String category,
            int windowDays,
            String invoiceRef,
            int version,
            String glAccount,
            double minimum,
            int expiresAt,
            LenientReconciliationBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.approved = approved;
        this.category = category;
        this.windowDays = windowDays;
        this.invoiceRef = invoiceRef;
        this.version = version;
        this.glAccount = glAccount;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCategory() {
        return category;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LenientReconciliationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LenientReconciliationBaselineStatus status) {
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

    public boolean canMoveTo(LenientReconciliationBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientReconciliationBaselineStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LenientReconciliationBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientReconciliationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient reconciliation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) windowDays + minimum) * 100.0) / 100.0;
    }

    public LenientReconciliationBaseline copy() {
        return new LenientReconciliationBaseline(
                code,
                label,
                summary,
                approved,
                category,
                windowDays,
                invoiceRef,
                version,
                glAccount,
                minimum,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
