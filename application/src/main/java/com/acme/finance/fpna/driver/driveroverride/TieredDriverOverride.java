package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;

/** A tiered driver override as the driver team keeps it. */
public final class TieredDriverOverride {
    private final String code;
    private final String label;
    private final int limit;
    private final String segment;
    private final String checksum;
    private final String costCenter;
    private TieredDriverOverrideStatus status;

    public TieredDriverOverride(
            String code,
            String label,
            int limit,
            String segment,
            String checksum,
            String costCenter,
            TieredDriverOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.segment = segment;
        this.checksum = checksum;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public String getSegment() {
        return segment;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public TieredDriverOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDriverOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredDriverOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredDriverOverrideStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == TieredDriverOverrideStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredDriverOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered driver override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public TieredDriverOverride copy() {
        return new TieredDriverOverride(code, label, limit, segment, checksum, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
