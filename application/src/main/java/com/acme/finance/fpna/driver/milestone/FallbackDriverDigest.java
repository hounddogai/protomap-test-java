package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;

/** A fallback driver digest as the driver team keeps it. */
public final class FallbackDriverDigest {
    private String code;
    private String name;
    private int durationMinutes;
    private final double ceiling;
    private final String invoiceRef;
    private String country;
    private final String channel;
    private final double discount;
    private final double maximum;
    private final double ratio;
    private final String counterparty;
    private FallbackDriverDigestStatus status;

    public FallbackDriverDigest(
            String code,
            String name,
            int durationMinutes,
            double ceiling,
            String invoiceRef,
            String country,
            String channel,
            double discount,
            double maximum,
            double ratio,
            String counterparty,
            FallbackDriverDigestStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.ceiling = ceiling;
        this.invoiceRef = invoiceRef;
        this.country = country;
        this.channel = channel;
        this.discount = discount;
        this.maximum = maximum;
        this.ratio = ratio;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public FallbackDriverDigestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDriverDigestStatus status) {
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

    public boolean canMoveTo(FallbackDriverDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FallbackDriverDigestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FallbackDriverDigestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDriverDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback driver digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback driver digest", code);
    }

    public double effectiveExposure() {
        return Math.round((maximum - ratio) * 100.0) / 100.0;
    }

    public FallbackDriverDigest copy() {
        return new FallbackDriverDigest(
                code,
                name,
                durationMinutes,
                ceiling,
                invoiceRef,
                country,
                channel,
                discount,
                maximum,
                ratio,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
