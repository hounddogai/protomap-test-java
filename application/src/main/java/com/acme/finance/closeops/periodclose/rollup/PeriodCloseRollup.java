package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A period close rollup. Its code is unique within a tenant. */
public final class PeriodCloseRollup {
    private final String code;
    private final String name;
    private final String ownerId;
    private String invoiceRef;
    private final Map<String, String> attributes;
    private final String glAccount;
    private int version;
    private final String title;
    private final int tenorDays;
    private final int bookingDate;
    private double maximum;
    private PeriodCloseRollupStatus status;

    public PeriodCloseRollup(
            String code,
            String name,
            String ownerId,
            String invoiceRef,
            Map<String, String> attributes,
            String glAccount,
            int version,
            String title,
            int tenorDays,
            int bookingDate,
            double maximum,
            PeriodCloseRollupStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.invoiceRef = invoiceRef;
        this.attributes = attributes;
        this.glAccount = glAccount;
        this.version = version;
        this.title = title;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public PeriodCloseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseRollupStatus status) {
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

    public boolean canMoveTo(PeriodCloseRollupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PeriodCloseRollupStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PeriodCloseRollupStatus.REVOKED || next == PeriodCloseRollupStatus.EXPIRED;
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

    public void moveTo(PeriodCloseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "period close rollup", code);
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

    public double netExposure() {
        return Math.round((maximum + (double) tenorDays) * 100.0) / 100.0;
    }

    public PeriodCloseRollup copy() {
        return new PeriodCloseRollup(
                code,
                name,
                ownerId,
                invoiceRef,
                attributes,
                glAccount,
                version,
                title,
                tenorDays,
                bookingDate,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
