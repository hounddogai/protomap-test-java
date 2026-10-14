package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tax lot profile. Its code is unique within a tenant. */
public final class TaxLotProfile {
    private final String code;
    private String title;
    private int endsAt;
    private final double amount;
    private final double rate;
    private int expiresAt;
    private final String source;
    private String externalRef;
    private final Map<String, String> attributes;
    private final String unit;
    private final double fxRate;
    private TaxLotProfileStatus status;

    public TaxLotProfile(
            String code,
            String title,
            int endsAt,
            double amount,
            double rate,
            int expiresAt,
            String source,
            String externalRef,
            Map<String, String> attributes,
            String unit,
            double fxRate,
            TaxLotProfileStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.amount = amount;
        this.rate = rate;
        this.expiresAt = expiresAt;
        this.source = source;
        this.externalRef = externalRef;
        this.attributes = attributes;
        this.unit = unit;
        this.fxRate = fxRate;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getRate() {
        return rate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSource() {
        return source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getUnit() {
        return unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public TaxLotProfileStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotProfileStatus status) {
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

    public boolean canMoveTo(TaxLotProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TaxLotProfileStatus.REVOKED || next == TaxLotProfileStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TaxLotProfileStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double effectiveLoad() {
        return Math.round(fxRate * (double) expiresAt * 100.0) / 100.0;
    }

    public TaxLotProfile copy() {
        return new TaxLotProfile(
                code,
                title,
                endsAt,
                amount,
                rate,
                expiresAt,
                source,
                externalRef,
                attributes,
                unit,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
