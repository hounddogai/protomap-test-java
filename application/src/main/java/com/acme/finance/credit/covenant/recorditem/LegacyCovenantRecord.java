package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a legacy covenant record and its current status. */
public final class LegacyCovenantRecord {
    private final String code;
    private final String title;
    private final double budget;
    private final double score;
    private final String costCenter;
    private final List<String> tags;
    private LegacyCovenantRecordStatus status;

    public LegacyCovenantRecord(
            String code,
            String title,
            double budget,
            double score,
            String costCenter,
            List<String> tags,
            LegacyCovenantRecordStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.score = score;
        this.costCenter = costCenter;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public double getScore() {
        return score;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public List<String> getTags() {
        return tags;
    }

    public LegacyCovenantRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCovenantRecordStatus status) {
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

    public boolean canMoveTo(LegacyCovenantRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LegacyCovenantRecordStatus.REJECTED;
            }
            case APPROVED -> {
                return next == LegacyCovenantRecordStatus.REJECTED;
            }
            case REJECTED -> {
                return next == LegacyCovenantRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyCovenantRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy covenant record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round((score + budget) * 100.0) / 100.0;
    }

    public LegacyCovenantRecord copy() {
        return new LegacyCovenantRecord(code, title, budget, score, costCenter, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
