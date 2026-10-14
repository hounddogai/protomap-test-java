package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a tax lot snapshot and its current status. */
public final class TaxLotSnapshot {
    private final String code;
    private final String name;
    private final String label;
    private final String channel;
    private final String invoiceRef;
    private final Map<String, String> attributes;
    private final double margin;
    private int version;
    private final boolean visible;
    private final double ratio;
    private final double cost;
    private TaxLotSnapshotStatus status;

    public TaxLotSnapshot(
            String code,
            String name,
            String label,
            String channel,
            String invoiceRef,
            Map<String, String> attributes,
            double margin,
            int version,
            boolean visible,
            double ratio,
            double cost,
            TaxLotSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.channel = channel;
        this.invoiceRef = invoiceRef;
        this.attributes = attributes;
        this.margin = margin;
        this.version = version;
        this.visible = visible;
        this.ratio = ratio;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMargin() {
        return margin;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCost() {
        return cost;
    }

    public TaxLotSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TaxLotSnapshotStatus.DRAINING || next == TaxLotSnapshotStatus.STOPPED;
            }
            case READY -> {
                return next == TaxLotSnapshotStatus.DRAINING || next == TaxLotSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                return next == TaxLotSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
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

    public double effectiveVolume() {
        return Math.round((cost - (double) version) * 100.0) / 100.0;
    }

    public TaxLotSnapshot copy() {
        return new TaxLotSnapshot(
                code,
                name,
                label,
                channel,
                invoiceRef,
                attributes,
                margin,
                version,
                visible,
                ratio,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
