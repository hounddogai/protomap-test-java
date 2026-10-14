package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A purchase card variance as the purchase card team keeps it. */
public final class PurchaseCardVariance {
    private final String code;
    private final String label;
    private final String unit;
    private final Map<String, String> attributes;
    private final String glAccount;
    private final int tenorDays;
    private int version;
    private int startsAt;
    private PurchaseCardVarianceStatus status;

    public PurchaseCardVariance(
            String code,
            String label,
            String unit,
            Map<String, String> attributes,
            String glAccount,
            int tenorDays,
            int version,
            int startsAt,
            PurchaseCardVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.attributes = attributes;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
        this.version = version;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public PurchaseCardVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardVarianceStatus status) {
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

    public boolean canMoveTo(PurchaseCardVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PurchaseCardVarianceStatus.PUBLISHED || next == PurchaseCardVarianceStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PurchaseCardVarianceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double adjustedTotal() {
        return Math.round(((double) tenorDays - (double) startsAt) * 100.0) / 100.0;
    }

    public PurchaseCardVariance copy() {
        return new PurchaseCardVariance(code, label, unit, attributes, glAccount, tenorDays, version, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
