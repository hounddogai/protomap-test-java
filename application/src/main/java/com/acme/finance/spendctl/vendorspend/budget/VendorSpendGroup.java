package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend group and its current status. */
public final class VendorSpendGroup {
    private String code;
    private String title;
    private String description;
    private int revision;
    private final int retries;
    private final double exposure;
    private VendorSpendGroupStatus status;

    public VendorSpendGroup(
            String code,
            String title,
            String description,
            int revision,
            int retries,
            double exposure,
            VendorSpendGroupStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.revision = revision;
        this.retries = retries;
        this.exposure = exposure;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getRetries() {
        return retries;
    }

    public double getExposure() {
        return exposure;
    }

    public VendorSpendGroupStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendGroupStatus status) {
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

    public boolean canMoveTo(VendorSpendGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == VendorSpendGroupStatus.QUEUED || next == VendorSpendGroupStatus.DONE;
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
                return next == VendorSpendGroupStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) retries * (double) revision * 100.0) / 100.0;
    }

    public VendorSpendGroup copy() {
        return new VendorSpendGroup(code, title, description, revision, retries, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
