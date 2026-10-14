package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One strict pool ledger, with what the planners need to act on it. */
public final class StrictPoolLedger {
    private final String code;
    private final String name;
    private final String description;
    private final String source;
    private final String unit;
    private final List<String> tags;
    private final String costCenter;
    private final int quantity;
    private StrictPoolLedgerStatus status;

    public StrictPoolLedger(
            String code,
            String name,
            String description,
            String source,
            String unit,
            List<String> tags,
            String costCenter,
            int quantity,
            StrictPoolLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.source = source;
        this.unit = unit;
        this.tags = tags;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSource() {
        return source;
    }

    public String getUnit() {
        return unit;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public StrictPoolLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPoolLedgerStatus status) {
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

    public boolean canMoveTo(StrictPoolLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictPoolLedgerStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StrictPoolLedgerStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictPoolLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict pool ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public StrictPoolLedger copy() {
        return new StrictPoolLedger(code, name, description, source, unit, tags, costCenter, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
