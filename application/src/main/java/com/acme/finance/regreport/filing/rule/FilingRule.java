package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A filing rule. Its code is unique within a tenant. */
public final class FilingRule {
    private final String code;
    private final String name;
    private final List<String> tags;
    private int startsAt;
    private final double taxRate;
    private int revision;
    private final String notes;
    private final String timezone;
    private final double minimum;
    private final String country;
    private FilingRuleStatus status;

    public FilingRule(
            String code,
            String name,
            List<String> tags,
            int startsAt,
            double taxRate,
            int revision,
            String notes,
            String timezone,
            double minimum,
            String country,
            FilingRuleStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.startsAt = startsAt;
        this.taxRate = taxRate;
        this.revision = revision;
        this.notes = notes;
        this.timezone = timezone;
        this.minimum = minimum;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getNotes() {
        return notes;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCountry() {
        return country;
    }

    public FilingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingRuleStatus.RUNNING || next == FilingRuleStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FilingRuleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "filing rule", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round(((double) startsAt - (double) revision) * 100.0) / 100.0;
    }

    public FilingRule copy() {
        return new FilingRule(code, name, tags, startsAt, taxRate, revision, notes, timezone, minimum, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
