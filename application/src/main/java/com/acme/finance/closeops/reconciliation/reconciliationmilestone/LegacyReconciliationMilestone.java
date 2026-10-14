package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;

/** One legacy reconciliation milestone, with what the planners need to act on it. */
public final class LegacyReconciliationMilestone {
    private final String code;
    private final String title;
    private final double margin;
    private final String invoiceRef;
    private final int tenorDays;
    private final int retries;
    private int version;
    private final double principal;
    private int endsAt;
    private final String locale;
    private LegacyReconciliationMilestoneStatus status;

    public LegacyReconciliationMilestone(
            String code,
            String title,
            double margin,
            String invoiceRef,
            int tenorDays,
            int retries,
            int version,
            double principal,
            int endsAt,
            String locale,
            LegacyReconciliationMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.retries = retries;
        this.version = version;
        this.principal = principal;
        this.endsAt = endsAt;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRetries() {
        return retries;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLocale() {
        return locale;
    }

    public LegacyReconciliationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyReconciliationMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyReconciliationMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyReconciliationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy reconciliation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) tenorDays * margin * 100.0) / 100.0;
    }

    public LegacyReconciliationMilestone copy() {
        return new LegacyReconciliationMilestone(
                code,
                title,
                margin,
                invoiceRef,
                tenorDays,
                retries,
                version,
                principal,
                endsAt,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
