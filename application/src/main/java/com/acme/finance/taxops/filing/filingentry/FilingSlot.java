package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.text.Text;

/** A filing slot. Its code is unique within a tenant. */
public final class FilingSlot {
    private final String code;
    private final String label;
    private final String checksum;
    private final String title;
    private final double ratio;
    private final String region;
    private int endsAt;
    private final int retries;
    private FilingSlotStatus status;

    public FilingSlot(
            String code,
            String label,
            String checksum,
            String title,
            double ratio,
            String region,
            int endsAt,
            int retries,
            FilingSlotStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.title = title;
        this.ratio = ratio;
        this.region = region;
        this.endsAt = endsAt;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public String getRegion() {
        return region;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRetries() {
        return retries;
    }

    public FilingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingSlotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(ratio * (double) retries * 100.0) / 100.0;
    }

    public FilingSlot copy() {
        return new FilingSlot(code, label, checksum, title, ratio, region, endsAt, retries, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
