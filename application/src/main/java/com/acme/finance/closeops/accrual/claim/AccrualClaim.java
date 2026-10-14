package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A accrual claim. Its code is unique within a tenant. */
public final class AccrualClaim {
    private final String code;
    private String label;
    private final int windowDays;
    private final double threshold;
    private final String invoiceRef;
    private String locale;
    private final double rate;
    private final String ownerId;
    private final Map<String, String> attributes;
    private AccrualClaimStatus status;

    public AccrualClaim(
            String code,
            String label,
            int windowDays,
            double threshold,
            String invoiceRef,
            String locale,
            double rate,
            String ownerId,
            Map<String, String> attributes,
            AccrualClaimStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.threshold = threshold;
        this.invoiceRef = invoiceRef;
        this.locale = locale;
        this.rate = rate;
        this.ownerId = ownerId;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getRate() {
        return rate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public AccrualClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualClaimStatus status) {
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

    public boolean canMoveTo(AccrualClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AccrualClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "accrual claim", code);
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

    public double effectiveTotal() {
        return Math.round((threshold + (double) windowDays) * 100.0) / 100.0;
    }

    public AccrualClaim copy() {
        return new AccrualClaim(
                code,
                label,
                windowDays,
                threshold,
                invoiceRef,
                locale,
                rate,
                ownerId,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
