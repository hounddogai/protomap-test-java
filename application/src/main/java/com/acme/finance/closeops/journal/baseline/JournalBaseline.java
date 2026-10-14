package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;

/** One journal baseline, with what the planners need to act on it. */
public final class JournalBaseline {
    private String code;
    private final String name;
    private String checksum;
    private final int capacity;
    private String label;
    private final double fxRate;
    private final String phone;
    private final String reviewer;
    private final String locale;
    private final double ratio;
    private JournalBaselineStatus status;

    public JournalBaseline(
            String code,
            String name,
            String checksum,
            int capacity,
            String label,
            double fxRate,
            String phone,
            String reviewer,
            String locale,
            double ratio,
            JournalBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.capacity = capacity;
        this.label = label;
        this.fxRate = fxRate;
        this.phone = phone;
        this.reviewer = reviewer;
        this.locale = locale;
        this.ratio = ratio;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLocale() {
        return locale;
    }

    public double getRatio() {
        return ratio;
    }

    public JournalBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(JournalBaselineStatus status) {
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

    public boolean canMoveTo(JournalBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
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
                return next == JournalBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(JournalBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((fxRate - ratio) * 100.0) / 100.0;
    }

    public JournalBaseline copy() {
        return new JournalBaseline(
                code,
                name,
                checksum,
                capacity,
                label,
                fxRate,
                phone,
                reviewer,
                locale,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
