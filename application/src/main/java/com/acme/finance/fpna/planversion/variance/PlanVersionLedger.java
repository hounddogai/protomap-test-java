package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One plan version ledger, with what the planners need to act on it. */
public final class PlanVersionLedger {
    private final String code;
    private final String label;
    private final String locale;
    private final String name;
    private final List<String> tags;
    private final String entityCode;
    private int createdAt;
    private PlanVersionLedgerStatus status;

    public PlanVersionLedger(
            String code,
            String label,
            String locale,
            String name,
            List<String> tags,
            String entityCode,
            int createdAt,
            PlanVersionLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.name = name;
        this.tags = tags;
        this.entityCode = entityCode;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public PlanVersionLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionLedgerStatus status) {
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

    public boolean canMoveTo(PlanVersionLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PlanVersionLedgerStatus.VALIDATED || next == PlanVersionLedgerStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PlanVersionLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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
        return (double) createdAt;
    }

    public PlanVersionLedger copy() {
        return new PlanVersionLedger(code, label, locale, name, tags, entityCode, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
