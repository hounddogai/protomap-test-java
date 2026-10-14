package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.text.Text;

/** A template manifest as the template team keeps it. */
public final class TemplateManifest {
    private final String code;
    private String title;
    private final double exposure;
    private double ratio;
    private final boolean visible;
    private TemplateManifestStatus status;

    public TemplateManifest(
            String code,
            String title,
            double exposure,
            double ratio,
            boolean visible,
            TemplateManifestStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.ratio = ratio;
        this.visible = visible;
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

    public double getExposure() {
        return exposure;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public boolean isVisible() {
        return visible;
    }

    public TemplateManifestStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == TemplateManifestStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == TemplateManifestStatus.SUSPENDED || next == TemplateManifestStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "template manifest", code);
    }

    public double projectedTotal() {
        return Math.round((exposure + ratio) * 100.0) / 100.0;
    }

    public TemplateManifest copy() {
        return new TemplateManifest(code, title, exposure, ratio, visible, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
