package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tax lot slot. Its code is unique within a tenant. */
public final class TaxLotSlot {
    private final String code;
    private String title;
    private final int durationMinutes;
    private final String unit;
    private double rate;
    private double cost;
    private double principal;
    private final int retries;
    private final Map<String, String> attributes;
    private final int quantity;
    private int expiresAt;
    private TaxLotSlotStatus status;

    public TaxLotSlot(
            String code,
            String title,
            int durationMinutes,
            String unit,
            double rate,
            double cost,
            double principal,
            int retries,
            Map<String, String> attributes,
            int quantity,
            int expiresAt,
            TaxLotSlotStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.rate = rate;
        this.cost = cost;
        this.principal = principal;
        this.retries = retries;
        this.attributes = attributes;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public TaxLotSlotStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot slot", code);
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
        return Math.round((rate + principal) * 100.0) / 100.0;
    }

    public TaxLotSlot copy() {
        return new TaxLotSlot(
                code,
                title,
                durationMinutes,
                unit,
                rate,
                cost,
                principal,
                retries,
                attributes,
                quantity,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
