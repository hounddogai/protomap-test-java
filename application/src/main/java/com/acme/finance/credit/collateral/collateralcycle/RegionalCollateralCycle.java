package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;

/** One regional collateral cycle, with what the planners need to act on it. */
public final class RegionalCollateralCycle {
    private String code;
    private final String label;
    private final String invoiceRef;
    private double weight;
    private double maximum;
    private final String checksum;
    private int version;
    private final boolean visible;
    private final boolean pinned;
    private int updatedAt;
    private RegionalCollateralCycleStatus status;

    public RegionalCollateralCycle(
            String code,
            String label,
            String invoiceRef,
            double weight,
            double maximum,
            String checksum,
            int version,
            boolean visible,
            boolean pinned,
            int updatedAt,
            RegionalCollateralCycleStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.weight = weight;
        this.maximum = maximum;
        this.checksum = checksum;
        this.version = version;
        this.visible = visible;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getChecksum() {
        return checksum;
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

    public boolean isPinned() {
        return pinned;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public RegionalCollateralCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCollateralCycleStatus status) {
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

    public boolean canMoveTo(RegionalCollateralCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RegionalCollateralCycleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalCollateralCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional collateral cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(maximum * (double) updatedAt * 100.0) / 100.0;
    }

    public RegionalCollateralCycle copy() {
        return new RegionalCollateralCycle(
                code,
                label,
                invoiceRef,
                weight,
                maximum,
                checksum,
                version,
                visible,
                pinned,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
