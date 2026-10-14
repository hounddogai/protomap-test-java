package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;

/** One filing manifest, with what the planners need to act on it. */
public final class FilingManifest {
    private final String code;
    private String name;
    private final double amount;
    private final int retries;
    private final int tenorDays;
    private FilingManifestStatus status;

    public FilingManifest(
            String code,
            String name,
            double amount,
            int retries,
            int tenorDays,
            FilingManifestStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public int getRetries() {
        return retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public FilingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FilingManifestStatus status) {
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

    public boolean canMoveTo(FilingManifestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FilingManifestStatus.RESOLVED || next == FilingManifestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == FilingManifestStatus.ARCHIVED;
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

    public void moveTo(FilingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing manifest", code);
    }

    public double netLoad() {
        return Math.round((amount - (double) retries) * 100.0) / 100.0;
    }

    public FilingManifest copy() {
        return new FilingManifest(code, name, amount, retries, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
