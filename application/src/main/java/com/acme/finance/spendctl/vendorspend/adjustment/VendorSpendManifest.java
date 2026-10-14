package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend manifest and its current status. */
public final class VendorSpendManifest {
    private final String code;
    private final String title;
    private int revision;
    private int endsAt;
    private final double maximum;
    private VendorSpendManifestStatus status;

    public VendorSpendManifest(
            String code,
            String title,
            int revision,
            int endsAt,
            double maximum,
            VendorSpendManifestStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.endsAt = endsAt;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public VendorSpendManifestStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendManifestStatus status) {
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

    public boolean canMoveTo(VendorSpendManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == VendorSpendManifestStatus.PUBLISHED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) endsAt - (double) revision) * 100.0) / 100.0;
    }

    public VendorSpendManifest copy() {
        return new VendorSpendManifest(code, title, revision, endsAt, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
