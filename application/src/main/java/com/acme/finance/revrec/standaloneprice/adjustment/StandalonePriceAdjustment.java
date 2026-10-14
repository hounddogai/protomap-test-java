package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A standalone price adjustment. Its code is unique within a tenant. */
public final class StandalonePriceAdjustment {
    private final String code;
    private String label;
    private String fiscalPeriod;
    private final Map<String, String> attributes;
    private int batchSize;
    private final String ownerId;
    private StandalonePriceAdjustmentStatus status;

    public StandalonePriceAdjustment(
            String code,
            String label,
            String fiscalPeriod,
            Map<String, String> attributes,
            int batchSize,
            String ownerId,
            StandalonePriceAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.attributes = attributes;
        this.batchSize = batchSize;
        this.ownerId = ownerId;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public StandalonePriceAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceAdjustmentStatus status) {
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

    public boolean canMoveTo(StandalonePriceAdjustmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceAdjustmentStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == StandalonePriceAdjustmentStatus.REVOKED || next == StandalonePriceAdjustmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == StandalonePriceAdjustmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double measuredValue() {
        return (double) batchSize;
    }

    public StandalonePriceAdjustment copy() {
        return new StandalonePriceAdjustment(code, label, fiscalPeriod, attributes, batchSize, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
