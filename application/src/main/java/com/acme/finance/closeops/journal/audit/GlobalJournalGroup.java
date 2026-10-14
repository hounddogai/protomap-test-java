package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a global journal group and its current status. */
public final class GlobalJournalGroup {
    private String code;
    private final String name;
    private final List<String> tags;
    private int version;
    private final int limit;
    private double margin;
    private final boolean visible;
    private final double threshold;
    private GlobalJournalGroupStatus status;

    public GlobalJournalGroup(
            String code,
            String name,
            List<String> tags,
            int version,
            int limit,
            double margin,
            boolean visible,
            double threshold,
            GlobalJournalGroupStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.version = version;
        this.limit = limit;
        this.margin = margin;
        this.visible = visible;
        this.threshold = threshold;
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

    public List<String> getTags() {
        return tags;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getLimit() {
        return limit;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getThreshold() {
        return threshold;
    }

    public GlobalJournalGroupStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalJournalGroupStatus status) {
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

    public boolean canMoveTo(GlobalJournalGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalJournalGroupStatus.GRANTED || next == GlobalJournalGroupStatus.REVOKED;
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

    public void moveTo(GlobalJournalGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global journal group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "global journal group", code);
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
        return Math.round((double) version * (double) limit * 100.0) / 100.0;
    }

    public GlobalJournalGroup copy() {
        return new GlobalJournalGroup(code, name, tags, version, limit, margin, visible, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
