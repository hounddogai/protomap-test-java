package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A vendor spend record. Its code is unique within a tenant. */
public final class VendorSpendRecord {
    private final String code;
    private String title;
    private double taxRate;
    private final String country;
    private final double interestRate;
    private final Map<String, String> attributes;
    private final double score;
    private final int valueDate;
    private final double cost;
    private final int bookingDate;
    private final boolean pinned;
    private VendorSpendRecordStatus status;

    public VendorSpendRecord(
            String code,
            String title,
            double taxRate,
            String country,
            double interestRate,
            Map<String, String> attributes,
            double score,
            int valueDate,
            double cost,
            int bookingDate,
            boolean pinned,
            VendorSpendRecordStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.country = country;
        this.interestRate = interestRate;
        this.attributes = attributes;
        this.score = score;
        this.valueDate = valueDate;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getCountry() {
        return country;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public VendorSpendRecordStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == VendorSpendRecordStatus.REJECTED || next == VendorSpendRecordStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == VendorSpendRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double weightedVolume() {
        return Math.round((interestRate + (double) bookingDate) * 100.0) / 100.0;
    }

    public VendorSpendRecord copy() {
        return new VendorSpendRecord(
                code,
                title,
                taxRate,
                country,
                interestRate,
                attributes,
                score,
                valueDate,
                cost,
                bookingDate,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
