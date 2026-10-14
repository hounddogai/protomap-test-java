package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A vendor spend profile. Its code is unique within a tenant. */
public final class VendorSpendProfile {
    private final String code;
    private final String title;
    private double exposure;
    private final int bookingDate;
    private final int batchSize;
    private final Map<String, String> attributes;
    private String currency;
    private final String contactEmail;
    private VendorSpendProfileStatus status;

    public VendorSpendProfile(
            String code,
            String title,
            double exposure,
            int bookingDate,
            int batchSize,
            Map<String, String> attributes,
            String currency,
            String contactEmail,
            VendorSpendProfileStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.bookingDate = bookingDate;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.currency = currency;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public VendorSpendProfileStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendProfileStatus status) {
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

    public boolean canMoveTo(VendorSpendProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == VendorSpendProfileStatus.REJECTED || next == VendorSpendProfileStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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
        return Math.round(exposure * (double) batchSize * 100.0) / 100.0;
    }

    public VendorSpendProfile copy() {
        return new VendorSpendProfile(
                code,
                title,
                exposure,
                bookingDate,
                batchSize,
                attributes,
                currency,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
