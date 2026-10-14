package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.text.Text;

/** One manual payment schedule entry, with what the planners need to act on it. */
public final class ManualPaymentScheduleEntry {
    private final String code;
    private final String label;
    private final int windowDays;
    private final int graceDays;
    private final double principal;
    private final int tenorDays;
    private final String invoiceRef;
    private final String unit;
    private int updatedAt;
    private final String checksum;
    private ManualPaymentScheduleEntryStatus status;

    public ManualPaymentScheduleEntry(
            String code,
            String label,
            int windowDays,
            int graceDays,
            double principal,
            int tenorDays,
            String invoiceRef,
            String unit,
            int updatedAt,
            String checksum,
            ManualPaymentScheduleEntryStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.graceDays = graceDays;
        this.principal = principal;
        this.tenorDays = tenorDays;
        this.invoiceRef = invoiceRef;
        this.unit = unit;
        this.updatedAt = updatedAt;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getUnit() {
        return unit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public ManualPaymentScheduleEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPaymentScheduleEntryStatus status) {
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

    public boolean canMoveTo(ManualPaymentScheduleEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ManualPaymentScheduleEntryStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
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
                return next == ManualPaymentScheduleEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ManualPaymentScheduleEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual payment schedule entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round(((double) updatedAt - (double) tenorDays) * 100.0) / 100.0;
    }

    public ManualPaymentScheduleEntry copy() {
        return new ManualPaymentScheduleEntry(
                code,
                label,
                windowDays,
                graceDays,
                principal,
                tenorDays,
                invoiceRef,
                unit,
                updatedAt,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
