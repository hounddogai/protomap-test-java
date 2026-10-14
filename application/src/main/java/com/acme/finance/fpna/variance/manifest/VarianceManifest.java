package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.text.Text;

/** A variance manifest. Its code is unique within a tenant. */
public final class VarianceManifest {
    private String code;
    private String label;
    private final double margin;
    private final boolean pinned;
    private String ownerId;
    private VarianceManifestStatus status;

    public VarianceManifest(
            String code,
            String label,
            double margin,
            boolean pinned,
            String ownerId,
            VarianceManifestStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.pinned = pinned;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public VarianceManifestStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceManifestStatus status) {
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

    public boolean canMoveTo(VarianceManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == VarianceManifestStatus.DRAINING || next == VarianceManifestStatus.STOPPED;
            }
            case WARMING -> {
                return next == VarianceManifestStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == VarianceManifestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(VarianceManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "variance manifest", code);
    }

    public double measuredValue() {
        return margin;
    }

    public VarianceManifest copy() {
        return new VarianceManifest(code, label, margin, pinned, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
