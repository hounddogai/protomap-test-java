package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rolling fund window as the fund team keeps it. */
public final class RollingFundWindow {
    private final String code;
    private String name;
    private final int quantity;
    private final String source;
    private final boolean active;
    private double floorValue;
    private final List<String> tags;
    private RollingFundWindowStatus status;

    public RollingFundWindow(
            String code,
            String name,
            int quantity,
            String source,
            boolean active,
            double floorValue,
            List<String> tags,
            RollingFundWindowStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.source = source;
        this.active = active;
        this.floorValue = floorValue;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public boolean isActive() {
        return active;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public List<String> getTags() {
        return tags;
    }

    public RollingFundWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFundWindowStatus status) {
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

    public boolean canMoveTo(RollingFundWindowStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingFundWindowStatus.GRANTED || next == RollingFundWindowStatus.EXPIRED;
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
                return next == RollingFundWindowStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingFundWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling fund window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling fund window", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round((double) quantity * floorValue * 100.0) / 100.0;
    }

    public RollingFundWindow copy() {
        return new RollingFundWindow(code, name, quantity, source, active, floorValue, tags, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
