package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.text.Text;

/** A legacy collateral entry. Its code is unique within a tenant. */
public final class LegacyCollateralEntry {
    private final String code;
    private String label;
    private int capacity;
    private final boolean archived;
    private int version;
    private final double budget;
    private double principal;
    private final int retries;
    private final String costCenter;
    private final String phone;
    private LegacyCollateralEntryStatus status;

    public LegacyCollateralEntry(
            String code,
            String label,
            int capacity,
            boolean archived,
            int version,
            double budget,
            double principal,
            int retries,
            String costCenter,
            String phone,
            LegacyCollateralEntryStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.archived = archived;
        this.version = version;
        this.budget = budget;
        this.principal = principal;
        this.retries = retries;
        this.costCenter = costCenter;
        this.phone = phone;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getBudget() {
        return budget;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getPhone() {
        return phone;
    }

    public LegacyCollateralEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCollateralEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyCollateralEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyCollateralEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy collateral entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(budget * (double) version * 100.0) / 100.0;
    }

    public LegacyCollateralEntry copy() {
        return new LegacyCollateralEntry(
                code,
                label,
                capacity,
                archived,
                version,
                budget,
                principal,
                retries,
                costCenter,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
