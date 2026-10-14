package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One journal threshold, with what the planners need to act on it. */
public final class JournalThreshold {
    private String code;
    private final String title;
    private final List<String> tags;
    private String unit;
    private String locale;
    private final String summary;
    private double rate;
    private final String segment;
    private JournalThresholdStatus status;

    public JournalThreshold(
            String code,
            String title,
            List<String> tags,
            String unit,
            String locale,
            String summary,
            double rate,
            String segment,
            JournalThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.unit = unit;
        this.locale = locale;
        this.summary = summary;
        this.rate = rate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getSummary() {
        return summary;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getSegment() {
        return segment;
    }

    public JournalThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(JournalThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                return next == JournalThresholdStatus.READY;
            }
            case WARMING -> {
                return next == JournalThresholdStatus.DRAINING;
            }
            case READY -> {
                return next == JournalThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "journal threshold", code);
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
        return rate;
    }

    public JournalThreshold copy() {
        return new JournalThreshold(code, title, tags, unit, locale, summary, rate, segment, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
