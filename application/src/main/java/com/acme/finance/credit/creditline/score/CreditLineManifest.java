package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A credit line manifest as the credit line team keeps it. */
public final class CreditLineManifest {
    private final String code;
    private final String label;
    private final String checksum;
    private final Map<String, String> attributes;
    private final String segment;
    private final int priority;
    private final int bookingDate;
    private final double amount;
    private CreditLineManifestStatus status;

    public CreditLineManifest(
            String code,
            String label,
            String checksum,
            Map<String, String> attributes,
            String segment,
            int priority,
            int bookingDate,
            double amount,
            CreditLineManifestStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.attributes = attributes;
        this.segment = segment;
        this.priority = priority;
        this.bookingDate = bookingDate;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSegment() {
        return segment;
    }

    public int getPriority() {
        return priority;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getAmount() {
        return amount;
    }

    public CreditLineManifestStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineManifestStatus status) {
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

    public boolean canMoveTo(CreditLineManifestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CreditLineManifestStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CreditLineManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "credit line manifest", code);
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
        return Math.round(((double) bookingDate - (double) priority) * 100.0) / 100.0;
    }

    public CreditLineManifest copy() {
        return new CreditLineManifest(
                code,
                label,
                checksum,
                attributes,
                segment,
                priority,
                bookingDate,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
