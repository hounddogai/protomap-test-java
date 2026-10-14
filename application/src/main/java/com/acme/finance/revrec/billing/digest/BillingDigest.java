package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.text.Text;

/** A billing digest as the billing team keeps it. */
public final class BillingDigest {
    private final String code;
    private final String label;
    private final int windowDays;
    private int endsAt;
    private final String country;
    private BillingDigestStatus status;

    public BillingDigest(
            String code,
            String label,
            int windowDays,
            int endsAt,
            String country,
            BillingDigestStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.endsAt = endsAt;
        this.country = country;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCountry() {
        return country;
    }

    public BillingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(BillingDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingDigestStatus next) {
        switch (status) {
            case NEW -> {
                return next == BillingDigestStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == BillingDigestStatus.FAILED;
            }
            case DONE -> {
                return next == BillingDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BillingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "billing digest", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) endsAt + (double) windowDays) * 100.0) / 100.0;
    }

    public BillingDigest copy() {
        return new BillingDigest(code, label, windowDays, endsAt, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
