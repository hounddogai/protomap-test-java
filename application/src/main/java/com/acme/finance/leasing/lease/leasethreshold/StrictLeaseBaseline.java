package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One strict lease baseline, with what the planners need to act on it. */
public final class StrictLeaseBaseline {
    private String code;
    private String title;
    private final List<String> tags;
    private final double margin;
    private String country;
    private StrictLeaseBaselineStatus status;

    public StrictLeaseBaseline(
            String code,
            String title,
            List<String> tags,
            double margin,
            String country,
            StrictLeaseBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.margin = margin;
        this.country = country;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMargin() {
        return margin;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public StrictLeaseBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(StrictLeaseBaselineStatus status) {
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

    public boolean canMoveTo(StrictLeaseBaselineStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictLeaseBaselineStatus.DONE;
            }
            case QUEUED -> {
                return next == StrictLeaseBaselineStatus.DONE || next == StrictLeaseBaselineStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == StrictLeaseBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictLeaseBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict lease baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict lease baseline", code);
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
        return margin;
    }

    public StrictLeaseBaseline copy() {
        return new StrictLeaseBaseline(code, title, tags, margin, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
