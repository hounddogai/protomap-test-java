package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;

/** A right of use manifest as the right of use team keeps it. */
public final class RightOfUseManifest {
    private final String code;
    private String title;
    private double minimum;
    private final boolean visible;
    private final String locale;
    private RightOfUseManifestStatus status;

    public RightOfUseManifest(
            String code,
            String title,
            double minimum,
            boolean visible,
            String locale,
            RightOfUseManifestStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.visible = visible;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLocale() {
        return locale;
    }

    public RightOfUseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseManifestStatus status) {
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

    public boolean canMoveTo(RightOfUseManifestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RightOfUseManifestStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RightOfUseManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return minimum;
    }

    public RightOfUseManifest copy() {
        return new RightOfUseManifest(code, title, minimum, visible, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
