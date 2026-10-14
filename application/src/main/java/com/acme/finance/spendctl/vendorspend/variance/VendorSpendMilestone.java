package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;

/** A vendor spend milestone. Its code is unique within a tenant. */
public final class VendorSpendMilestone {
    private final String code;
    private final String name;
    private int version;
    private final String description;
    private final String label;
    private final String timezone;
    private VendorSpendMilestoneStatus status;

    public VendorSpendMilestone(
            String code,
            String name,
            int version,
            String description,
            String label,
            String timezone,
            VendorSpendMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.description = description;
        this.label = label;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public VendorSpendMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendMilestoneStatus status) {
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

    public boolean canMoveTo(VendorSpendMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == VendorSpendMilestoneStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == VendorSpendMilestoneStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) version;
    }

    public VendorSpendMilestone copy() {
        return new VendorSpendMilestone(code, name, version, description, label, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
