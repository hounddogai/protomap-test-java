package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pool baseline. Its code is unique within a tenant. */
public final class PoolBaseline {
    private String code;
    private String label;
    private final String fiscalPeriod;
    private final int valueDate;
    private final double margin;
    private final List<String> tags;
    private PoolBaselineStatus status;

    public PoolBaseline(
            String code,
            String label,
            String fiscalPeriod,
            int valueDate,
            double margin,
            List<String> tags,
            PoolBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.valueDate = valueDate;
        this.margin = margin;
        this.tags = tags;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMargin() {
        return margin;
    }

    public List<String> getTags() {
        return tags;
    }

    public PoolBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PoolBaselineStatus status) {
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

    public boolean canMoveTo(PoolBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PoolBaselineStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PoolBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) valueDate + margin) * 100.0) / 100.0;
    }

    public PoolBaseline copy() {
        return new PoolBaseline(code, label, fiscalPeriod, valueDate, margin, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
