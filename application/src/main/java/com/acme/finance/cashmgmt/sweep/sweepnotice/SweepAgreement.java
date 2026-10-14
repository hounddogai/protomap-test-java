package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A sweep agreement as the sweep team keeps it. */
public final class SweepAgreement {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final double floorValue;
    private final int bookingDate;
    private final double discount;
    private final double weight;
    private int expiresAt;
    private int version;
    private final Map<String, String> attributes;
    private final String name;
    private SweepAgreementStatus status;

    public SweepAgreement(
            String code,
            String label,
            String invoiceRef,
            double floorValue,
            int bookingDate,
            double discount,
            double weight,
            int expiresAt,
            int version,
            Map<String, String> attributes,
            String name,
            SweepAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.floorValue = floorValue;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.weight = weight;
        this.expiresAt = expiresAt;
        this.version = version;
        this.attributes = attributes;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getWeight() {
        return weight;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getName() {
        return name;
    }

    public SweepAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(SweepAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SweepAgreementStatus.DRAINING || next == SweepAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                return next == SweepAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SweepAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double projectedValue() {
        return Math.round(floorValue * (double) bookingDate * 100.0) / 100.0;
    }

    public SweepAgreement copy() {
        return new SweepAgreement(
                code,
                label,
                invoiceRef,
                floorValue,
                bookingDate,
                discount,
                weight,
                expiresAt,
                version,
                attributes,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
