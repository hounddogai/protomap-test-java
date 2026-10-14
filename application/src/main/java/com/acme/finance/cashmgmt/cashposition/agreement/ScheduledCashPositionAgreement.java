package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scheduled cash position agreement as the cash position team keeps it. */
public final class ScheduledCashPositionAgreement {
    private String code;
    private final String name;
    private final int valueDate;
    private String label;
    private final double margin;
    private final List<String> tags;
    private ScheduledCashPositionAgreementStatus status;

    public ScheduledCashPositionAgreement(
            String code,
            String name,
            int valueDate,
            String label,
            double margin,
            List<String> tags,
            ScheduledCashPositionAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.label = label;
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

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public List<String> getTags() {
        return tags;
    }

    public ScheduledCashPositionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCashPositionAgreementStatus status) {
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

    public boolean canMoveTo(ScheduledCashPositionAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledCashPositionAgreementStatus.APPROVED || next == ScheduledCashPositionAgreementStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ScheduledCashPositionAgreementStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCashPositionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled cash position agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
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

    public double netLoad() {
        return Math.round((margin + (double) valueDate) * 100.0) / 100.0;
    }

    public ScheduledCashPositionAgreement copy() {
        return new ScheduledCashPositionAgreement(code, name, valueDate, label, margin, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
