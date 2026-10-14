package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.text.Text;

/** A withholding entry. Its code is unique within a tenant. */
public final class WithholdingEntry {
    private String code;
    private final String label;
    private int limit;
    private final int valueDate;
    private int expiresAt;
    private final boolean visible;
    private final String costCenter;
    private final double minimum;
    private WithholdingEntryStatus status;

    public WithholdingEntry(
            String code,
            String label,
            int limit,
            int valueDate,
            int expiresAt,
            boolean visible,
            String costCenter,
            double minimum,
            WithholdingEntryStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.valueDate = valueDate;
        this.expiresAt = expiresAt;
        this.visible = visible;
        this.costCenter = costCenter;
        this.minimum = minimum;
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

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getMinimum() {
        return minimum;
    }

    public WithholdingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingEntryStatus status) {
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

    public boolean canMoveTo(WithholdingEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "withholding entry", code);
    }

    public double effectiveLoad() {
        return Math.round((double) expiresAt * minimum * 100.0) / 100.0;
    }

    public WithholdingEntry copy() {
        return new WithholdingEntry(code, label, limit, valueDate, expiresAt, visible, costCenter, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
