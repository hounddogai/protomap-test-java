package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.text.Text;

/** A seasonal nexus slot. Its code is unique within a tenant. */
public final class SeasonalNexusSlot {
    private final String code;
    private final String name;
    private final double threshold;
    private final String costCenter;
    private final String externalRef;
    private final double minimum;
    private final String title;
    private final String summary;
    private final String counterparty;
    private SeasonalNexusSlotStatus status;

    public SeasonalNexusSlot(
            String code,
            String name,
            double threshold,
            String costCenter,
            String externalRef,
            double minimum,
            String title,
            String summary,
            String counterparty,
            SeasonalNexusSlotStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.costCenter = costCenter;
        this.externalRef = externalRef;
        this.minimum = minimum;
        this.title = title;
        this.summary = summary;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public SeasonalNexusSlotStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalNexusSlotStatus status) {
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

    public boolean canMoveTo(SeasonalNexusSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == SeasonalNexusSlotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalNexusSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal nexus slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal nexus slot", code);
    }

    public double projectedExposure() {
        return Math.round(threshold * minimum * 100.0) / 100.0;
    }

    public SeasonalNexusSlot copy() {
        return new SeasonalNexusSlot(
                code,
                name,
                threshold,
                costCenter,
                externalRef,
                minimum,
                title,
                summary,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
